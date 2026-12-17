import {api, multipart, $, escapeText as esc, submit, modal, notice} from './api.js'
import {binary} from './attachment.js'

export function avatar(user) {
  const initial = Array.from(user?.username || '?')[0]
  return `<span class="avatar" style="--h:${initial.codePointAt(0)%250+80}" data-photo="${esc(user?.profileId)}">${esc(initial)}</span>`
}

export function photos(root) {
  for (const element of root.querySelectorAll('[data-photo]:not([data-photo=""])')) {
    binary(element.dataset.photo).then(file => {
      if (!file.image) return
      const image = new Image()
      image.src = file.url
      image.alt = ''
      element.replaceChildren(image)
    }).catch(() => {})
  }
}

export function userFields(user) {
  return `<label class="upload">${avatar(user)} 프로필 사진 선택<input hidden type="file" name="profile" accept="image/*"></label>
    <label>사용자 이름<input required name="username" autocomplete="username" value="${esc(user?.username)}"></label>
    <label>이메일<input required type="email" name="email" autocomplete="email" value="${esc(user?.email)}"></label>
    <label>비밀번호<input required type="password" name="password" autocomplete="new-password" placeholder="${user ? '유지하려면 기존 비밀번호 입력' : '비밀번호 입력'}"></label>`
}

export function preview(form) {
  photos(form)
  form.elements.profile.onchange = event => {
    const file = event.target.files[0]
    if (!file) return
    const image = new Image()
    image.onload = image.onerror = () => URL.revokeObjectURL(image.src)
    image.src = URL.createObjectURL(file)
    form.querySelector('.avatar').replaceChildren(image)
  }
}

export function saveUser({username, email, password, profile}, id) {
  username = username.trim()
  if (!username || !password.trim()) throw new Error('이름과 비밀번호를 입력해 주세요.')
  const body = id ? {newUsername:username,newEmail:email,newPassword:password} : {username,email,password}
  const data = multipart(id ? 'userUpdateRequest' : 'userCreateRequest', body, 'profile', profile.size ? [profile] : [])
  return api(id ? 'user/update?userId=' + id : 'user/create', id ? 'PUT' : 'POST', data)
}

export function members(users, me, refresh) {
  function identity(user) {
    return `<span class="portrait ${user.online ? 'online' : ''}">${avatar(user)}</span><span class="truncate">${esc(user.username)}</span>`
  }
  const memberList = $('#members')
  const selfButton = $('#self')
  const dialog = $('dialog')
  $('#count').textContent = users.length
  memberList.innerHTML = [true,false].map(online => {
    const group = users.filter(user => user.online === online)
    return `<h3>${online ? '온라인' : '오프라인'} · ${group.length}</h3>` +
      group.map(user => '<button data-id="' + user.id + '">' + identity(user) + '</button>').join('')
  }).join('')
  selfButton.innerHTML = identity(me)
  photos($('nav footer'))
  photos(memberList)
  selfButton.onclick = $('#settings').onclick = () => {
    const form = modal('내 정보 수정','<form>' + userFields(me) + '<button class="primary">저장</button></form>')
    preview(form)
    submit(form, async values => {
      await saveUser(values, me.id)
      dialog.close()
      notice('내 정보를 저장했어요.')
      refresh()
    })
  }
  memberList.onclick = event => {
    const user = users.find(item => item.id === event.target.closest('button')?.dataset.id)
    if (!user) return
    modal(user.username, '<div class="profile">' + avatar(user) + (user.online ? '온라인' : '오프라인') + '</div>')
    photos(dialog)
  }
}
